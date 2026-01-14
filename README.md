## Learning Outcome 1
I choose to use Trunk-Based Development for this project, since the benefits are faster deployments, faster iterations, daily deploymentys.
Its alos better fitted since I am single developers so no need for complex feature branches with relase notes in the main branch
like in Git-Flow.
Cons of the trunk based are that it can be harder to manage large features, and it requires a high level of discipline from developers to ensure that the main branch is always in a deployable state.
Overall, I believe that Trunk-Based Development is the best fit for this project given its simplicity and focus on continuous delivery.


## Learning Outcome 2
Here I am going to demonstrate merge conflicts, branching problems and explain how I resolved them.
1. Merge Conflicts:
   - Scenario: Two developers made changes to the same line of code in a file.
   - Resolution: I used Git's built-in merge conflict resolution tools to identify the conflicting lines. I manually reviewed the changes and decided which version to keep or how to combine them. After resolving the conflicts, I tested the code to ensure it worked as expected before committing the changes.
2. Branching Problems:
   - Scenario: A developer created a feature branch but forgot to pull the latest changes from the main branch before starting work, leading to outdated code.
   - Resolution: I advised the developer to always pull the latest changes from the main branch before creating a new feature branch. In this case, I helped the developer rebase their feature branch onto the latest main branch to incorporate the recent changes. After resolving any conflicts that arose during the rebase, we tested the code to ensure everything functioned correctly before merging the feature branch back into the main branch.
   - Overall, effective communication and adherence to best practices in version control helped us resolve these issues efficiently.

## Learning Outcome 3


## Learning Outcome 4
Continuous Integration (CI) is important for this project because it helps keep the code stable and reduces errors as the application grows. With CI, the project is automatically built and tested every time new code is added.

CI improves the development workflow by giving fast feedback to developers. Instead of finding problems later, issues are detected early when changes are small and easier to fix. This saves time and reduces the risk of breaking existing functionality.

CI also supports teamwork by making sure that everyone’s changes are tested in the same way. This helps avoid integration problems and ensures that the code works correctly for all team members.

## Learning Outcome 5
Agent token: 9JlWb3uXvnhJyNBfWKw1zsrxFoxUyGKPe5G1JNlUmUyAjt8uPQpLJQQJ99CAACAAAAALl7jIAAASAZDO2c0U
./run.sh to start the agent defined in the pool of self hosted agents.

## Learning Outcome 6
The CD will fetch the latest build artifact from the CI pipeline and deploy it to the docker hub registry.

## Learning Outcome 7
docker-compose up --build