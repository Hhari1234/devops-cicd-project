# AWS CLI and LocalStack

AWS CLI 2.43.3 is installed. No AWS profiles or credentials were configured,
no AWS API calls were made, and no cloud resources were created. LocalStack
was not installed or started because its current startup flow requires an
auth token; no account or token was created.

## Offline CLI shape examples

These skeleton commands do not call AWS. Specify a region because there is no
local default region:

```powershell
aws ec2 describe-vpcs --generate-cli-skeleton output --region us-east-1
aws ec2 describe-subnets --generate-cli-skeleton output --region us-east-1
aws ec2 describe-security-groups --generate-cli-skeleton output --region us-east-1
aws ec2 describe-instances --generate-cli-skeleton output --region us-east-1
aws iam list-users --generate-cli-skeleton input --region us-east-1
aws s3api list-buckets --generate-cli-skeleton output --region us-east-1
```

These validate command shapes only; they are not evidence of an AWS deployment
or successful service response. Do not run live commands or create
billable resources as part of this project without explicit approval.

LocalStack simulation remains pending the user's decision to obtain and
configure its required auth token. Do not place that token in source control,
logs, or this guide.
