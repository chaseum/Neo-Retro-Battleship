---
name: verify
description: Run the local Neo-Retro Battleship smoke check and report what appeared.
---

# Verify Neo-Retro Battleship

1. With JDK 21 and Maven, run `mvn compile` from the repo root.
2. Run `java -cp target/classes com.chase.battleship.cli.SmokeTestMain`. Report the game totals and any turn caps.
3. Run `java -cp target/classes com.chase.battleship.cli.BattleshipCli`. Enter `x`, then `7`. Check for Invalid option, the menu again and Goodbye!
4. Report the compile result and what the terminal printed. This offline check leaves JavaFX and online play untested.
