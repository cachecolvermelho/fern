package actors

import org.apache.pekko.actor.typed.Behavior
import org.apache.pekko.actor.typed.scaladsl.Behaviors
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent

object CommandActor {

  sealed trait CommandMessage
  case class Ping(event: SlashCommandInteractionEvent) extends CommandMessage
    
  def apply(): Behavior[CommandMessage] = Behaviors.receive { (context, message) =>
    message match {
        case Ping(event) =>
        event.reply("Pong!").queue()
        context.log.info("Comando /ping processado")
    }
    Behaviors.same
  }
}
