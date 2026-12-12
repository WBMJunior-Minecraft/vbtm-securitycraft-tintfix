# VBTM SecurityCraft Tint Fix

NeoForge 1.21.1, SecurityCraft 1.10.2.1, client-only. SecurityCraft's reinforced-block and disguisable-block colour
handlers call `level.getBlockEntity(pos)` without checking for a null level. Vanilla's `BlockColors.getColor` is
called with a null level when a block is drawn outside a world, which is what Tempad's "New Location" screen does,
so the client crashed near reinforced blocks. One `@Redirect` makes the five lookups in those four colour lambdas
null-safe. Harmless on a server.

Build: `gradle build` with the SecurityCraft jar in `libs/` (git-ignored).

## License

LGPL-3.0-only. See [LICENSE.md](LICENSE.md) and [COPYING](COPYING). By Wesley and Claude.
