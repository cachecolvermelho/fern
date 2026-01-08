package actors

import io.circe.parser._
import io.circe.Json

import scala.util.Random

import org.apache.pekko.actor.typed.Behavior
import org.apache.pekko.actor.typed.scaladsl.Behaviors
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent

object CommandActor {

  sealed trait CommandMessage
  case class Ping(event: SlashCommandInteractionEvent) extends CommandMessage
  case class Process(json: String, event: SlashCommandInteractionEvent) extends CommandMessage
  case class DiceRoll(dice: String, event: SlashCommandInteractionEvent) extends CommandMessage
    
  def apply(): Behavior[CommandMessage] = Behaviors.receive { (context, message) =>
    message match {
        case Ping(event) =>
        event.reply("Pong!").queue()

        case Process(jsonMsg, event) => 
          parse(jsonMsg) match {
            case Left(err) => 
              event.reply("That's not a JSON.").setEphemeral(true).queue()
            
            case Right(json) => 
              json.asObject match {
                case Some(obj) => 
                  val fields: Map[String, Json] = obj.toMap

                  val result = fields
                    .map { case (key, value) => 
                      s"$key: ${value.noSpaces}"  
                    }
                    .mkString("\n")

                  event.reply(result).queue()

                case None =>
                  event.reply("That's not a JSON.").setEphemeral(true).queue()
              }
          }

        case DiceRoll(dice, event) =>
          val diceinfo = dice.split("d") 
          val dices = diceinfo(0).toInt
          val faces = diceinfo(1).toInt

          var total = 0
          for(_ <- 1 to dices)
          {
            total = total + Random.nextInt(faces) + 1
          }

          event.reply(total.toString()).queue()
        
    }
    Behaviors.same
  }
}
