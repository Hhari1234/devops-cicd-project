import argparse
import json
import sys
from pathlib import Path


def copy_fields(source, fields, expected_type):
    copied = {}
    for field in fields:
        value = source.get(field)
        if type(value) is expected_type:
            copied[field] = value
    return copied


def sanitize_report(report):
    if not isinstance(report, dict):
        raise ValueError("Invalid Trivy report.")

    results = report.get("Results", [])
    if results is None:
        results = []
    if not isinstance(results, list):
        raise ValueError("Invalid Trivy results.")

    safe_report = copy_fields(report, ("SchemaVersion",), int)
    safe_report.update(
        copy_fields(report, ("ArtifactName", "ArtifactType"), str)
    )
    safe_report["Results"] = []

    for result in results:
        if not isinstance(result, dict):
            raise ValueError("Invalid Trivy result.")

        safe_result = copy_fields(result, ("Target", "Class", "Type"), str)
        findings = result.get("Secrets", [])
        if findings is None:
            findings = []
        if not isinstance(findings, list):
            raise ValueError("Invalid Trivy secret findings.")

        safe_findings = []
        for finding in findings:
            if not isinstance(finding, dict):
                raise ValueError("Invalid Trivy secret finding.")

            safe_finding = copy_fields(
                finding,
                ("RuleID", "Category", "Severity", "Title"),
                str,
            )
            safe_finding.update(
                copy_fields(finding, ("StartLine", "EndLine"), int)
            )
            safe_findings.append(safe_finding)

        if safe_findings:
            safe_result["Secrets"] = safe_findings
        safe_report["Results"].append(safe_result)

    return safe_report


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("raw_report", type=Path)
    parser.add_argument("sanitized_report", type=Path)
    args = parser.parse_args()

    if args.raw_report.resolve() == args.sanitized_report.resolve():
        parser.error("raw and sanitized report paths must differ")

    try:
        with args.raw_report.open(encoding="utf-8") as report_file:
            safe_report = sanitize_report(json.load(report_file))
        with args.sanitized_report.open("w", encoding="utf-8") as report_file:
            json.dump(safe_report, report_file, separators=(",", ":"))
            report_file.write("\n")
    except (OSError, ValueError):
        print("Unable to sanitize Trivy secret report.", file=sys.stderr)
        return 1

    return 0


if __name__ == "__main__":
    sys.exit(main())
