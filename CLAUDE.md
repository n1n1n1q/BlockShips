# BlockShips in UCUCraft

The UCUCraft changes are on `ucucraft/era-gates`. Countries owns fleet policy and recipe gates. This checkout owns the launch, assembly and pilot checks. Follow the [fork build instructions](README.md#ucucraft-edition) and update the [workspace map](https://github.com/ucucraft/ucucraft-map/blob/main/WORKSPACE_MAP.md) when either contract changes. The UCUCraft [plugin conventions](https://github.com/ucucraft/ucucraft-map/blob/main/CONVENTIONS.md) do not apply here (upstream fork), except that action-bar text goes through `util/ActionBars` so the Weather season line yields to it.

- build with `make build`
- all temporary stuff goes in `.temp/`, and don't bother deleting it. don't use system `/tmp/`
- avoid meaningless fluff around bash commands -- stuff like printing dividers between the commands. just run em
