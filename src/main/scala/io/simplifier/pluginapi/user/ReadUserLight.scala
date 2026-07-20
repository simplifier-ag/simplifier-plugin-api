package io.simplifier.pluginapi.user

import io.simplifier.pluginapi.rest.PluginApiMessage


/**
  * Lightweight variant of [[ReadUser]] that resolves only the name/contact-related fields of a user,
  * without the cost of loading roles, groups, attributes and permission metadata.
  */
object ReadUserLight {

  abstract class request extends PluginApiMessage
  case class byId(userId: Long) extends request
  case class byLogin(userLogin: String) extends request

  abstract class result
  case class userLight(success: Boolean,
                       id: Long,
                       loginName: String,
                       firstName: String,
                       lastName: String,
                       salutation: Option[String],
                       email: String) extends result

  case class error(success: Boolean, msg: String) extends result {
    def this(msg: String) = this(false, msg)
  }
}
