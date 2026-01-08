import org.apache.pekko.actor.typed.ActorSystem
import org.apache.pekko.actor.typed.scaladsl.Behaviors
import net.dv8tion.jda.api.JDABuilder
import net.dv8tion.jda.api.entities.Activity
import net.dv8tion.jda.api.interactions.commands.build.Commands
import net.dv8tion.jda.api.interactions.commands.OptionType

import actors.CommandActor
import discord.BotListener

object Main extends App {

  val actorSystem = ActorSystem(CommandActor(), "CommandActorSystem")

  val token = sys.env("DISCORD_TOKEN")

  val jda = JDABuilder.createDefault(token)
    .enableIntents(net.dv8tion.jda.api.requests.GatewayIntent.MESSAGE_CONTENT)
    .addEventListeners(new BotListener(actorSystem))
    .setActivity(Activity.playing("with Pekko!"))
    .build()

  jda.awaitReady()
  println("Bot online!")

  jda.updateCommands().addCommands(
    Commands.slash("ping", "Responds Pong!"),
    Commands.slash("process", "Process a JSON")
    .addOption(OptionType.STRING, "json", "JSON", true),
    Commands.slash("diceroll", "Roll a dice")
    .addOption(OptionType.STRING, "dice", "Dice (example: 1d20 rolls 1 dice with 20 faces)")
  ).queue()

  while (true) {
    Thread.sleep(1000)
  }

}
