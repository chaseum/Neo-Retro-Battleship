# Neo-Retro Battleship security (draft to edit)

The [lobby server](../src/main/java/com/chase/battleship/net/RendezvousServer.java) associates a code with the host IP and port. Anyone who knows the code can request that address. The server also prints the code and address.

Use local play for routine checks. Keep lobby logs private. See the [protocol](networking_protocol.md) for the messages.
