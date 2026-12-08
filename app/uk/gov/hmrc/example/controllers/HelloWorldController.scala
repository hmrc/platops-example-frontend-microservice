/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.example.controllers

import play.api.i18n.Messages

import javax.inject.{Inject, Singleton}
import play.api.mvc.*
import uk.gov.hmrc.example.views.html.HelloWorldPage
import uk.gov.hmrc.play.bootstrap.frontend.controller.FrontendController

import scala.concurrent.Future
import play.api.{Logging, Configuration}

@Singleton
class HelloWorldController @Inject()(
  configuration : Configuration,
  mcc           : MessagesControllerComponents,
  helloWorldPage: HelloWorldPage
) extends FrontendController(mcc) with Logging:

  val helloWorld: Action[AnyContent] = Action.async:
   request =>
    given RequestHeader = request
    given Messages      = request.messages
    logger.warn("IA signInUrl:" + configuration.get[String]("internal-auth.signInUrl"))
    logger.warn("IA signInUrl base64:" + configuration.get[String]("internal-auth.signInUrl.base64"))
    Future.successful(Ok(helloWorldPage()))
