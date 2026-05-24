# Superpowers (project-local)

Agent skills from [obra/superpowers](https://github.com/obra/superpowers), vendored for this repository.

- **Version:** 5.1.0
- **License:** MIT
- **Skills path:** `.cursor/skills/`

Cursor auto-discovers skills from `.cursor/skills/` at session start. The `sessionStart` hook injects the `using-superpowers` bootstrap so agents know when and how to invoke skills.

## Skills included

| Skill | Use when |
| --- | --- |
| `using-superpowers` | Starting any conversation — how to find and apply skills |
| `brainstorming` | Exploring ideas before writing code |
| `writing-plans` | Breaking approved designs into implementation tasks |
| `executing-plans` | Running plans in batches with checkpoints |
| `subagent-driven-development` | Task-by-task subagent execution with review |
| `test-driven-development` | RED-GREEN-REFACTOR implementation |
| `systematic-debugging` | Structured root-cause investigation |
| `verification-before-completion` | Proving fixes before declaring done |
| `using-git-worktrees` | Isolated branches for parallel work |
| `dispatching-parallel-agents` | Concurrent subagent workflows |
| `requesting-code-review` | Pre-review checklist between tasks |
| `receiving-code-review` | Responding to review feedback |
| `finishing-a-development-branch` | Merge/PR/cleanup when work is complete |
| `writing-skills` | Authoring new skills |

## Updating

To refresh from upstream:

```bash
git clone --depth 1 https://github.com/obra/superpowers.git /tmp/superpowers
cp -r /tmp/superpowers/skills/* .cursor/skills/
cp /tmp/superpowers/hooks/session-start .cursor/hooks/session-start
chmod +x .cursor/hooks/session-start
```

Then update the version line in this file from `superpowers/package.json`.
