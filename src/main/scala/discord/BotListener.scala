package discord

import org.apache.pekko.actor.typed.ActorRef
import org.apache.pekko.actor.typed.scaladsl.Behaviors
import net.dv8tion.jda.api.hooks.ListenerAdapter
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent
import actors.CommandActor

class BotListener(commandActor: ActorRef[CommandActor.CommandMessage]) extends ListenerAdapter {

  override def onSlashCommandInteraction(event: SlashCommandInteractionEvent): Unit = {
    event.getName match {
      case "ping" => commandActor ! CommandActor.Ping(event)
      case "process" => 
        val jsonMsg = event.getOption("json").getAsString
        commandActor ! CommandActor.Process(jsonMsg, event)
      case "diceroll" =>
        val dice = event.getOption("dice").getAsString
        commandActor ! CommandActor.DiceRoll(dice, event)
    }
  }
}
