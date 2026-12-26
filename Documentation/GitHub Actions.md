# GitHub Actions

## Setup

1. Install GitHub CLI:
    ```
    winget install --id GitHub.cli
    ```
2. Restart PowerShell:`exit` then reopen
3. Add Account: Use HTTPS
    ```
    gh auth login
    ```
4. Check Account:
    ```
    gh auth status
    ```
5. Switch Account:
    ```
    gh auth switch --user "{user}"
    ```

## Workflows

1. List of Workflows: `gh workflow list`

## Actions Process

1. Run Workflow:
    ```
    gh workflow run {github.workflow_name_only}.yml --ref "{git.branch_name}"
    ```
2. Get Workflow ID:
    ```
    gh run list --workflow {github.workflow_name_only}.yml --limit 1 --branch "{git.branch_name}"
    ```
3. Check Action Status:
    ```
    gh run watch {workflow.id} --exit-status
    ```
4. Download Artifacts:
    ```
    gh run download {workflow.id} -D "{destination_folder_name}"
    ```