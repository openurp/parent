/*
 * Copyright © 2005, The Beangle Software.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.openurp.parent

import sbt.*

object Dependencies {
  val beangle_commons = "org.beangle.commons" % "beangle-commons" % "6.3.9"

  val beangle_jdbc = "org.beangle.jdbc" % "beangle-jdbc" % "1.1.21"
  val beangle_data_model = "org.beangle.data" % "beangle-data-model" % "5.12.16"
  val beangle_data_hibernate = "org.beangle.data" % "beangle-data-hibernate" % "5.12.16"
  val beangle_cdi = "org.beangle.cdi" % "beangle-cdi" % "0.10.9"

  val beangle_cache = "org.beangle.cache" % "beangle-cache" % "0.1.24"
  val beangle_template = "org.beangle.template" % "beangle-template" % "0.2.15"

  val beangle_web = "org.beangle.web" % "beangle-web" % "0.7.12"
  val beangle_webmvc = "org.beangle.webmvc" % "beangle-webmvc" % "0.15.6"
  val beangle_bui_bootstrap = "org.beangle.bui" % "beangle-bui-bootstrap" % "0.9.7"
  val beangle_bui_tag = "org.beangle.bui" % "beangle-bui-tag" % "0.9.7"
  val beangle_serializer = "org.beangle.serializer" % "beangle-serializer" % "0.1.30"

  val beangle_security = "org.beangle.security" % "beangle-security" % "4.5.6"
  val beangle_ids = "org.beangle.ids" % "beangle-ids" % "0.4.23"

  val beangle_event = "org.beangle.event" % "beangle-event" % "0.1.12"
  val beangle_config = "org.beangle.config" % "beangle-config" % "1.1.12"

  val beangle_ems_app = "org.beangle.ems" % "beangle-ems-app" % "4.20.24"
  val beangle_doc_pdf = "org.beangle.doc" % "beangle-doc-pdf" % "0.5.17"
  val beangle_doc_docx = "org.beangle.doc" % "beangle-doc-docx" % "0.5.17"
  val beangle_doc_excel = "org.beangle.doc" % "beangle-doc-excel" % "0.5.17"
  val beangle_doc_html = "org.beangle.doc" % "beangle-doc-html" % "0.5.17"
  val beangle_transfer = "org.beangle.transfer" % "beangle-transfer" % "0.0.11"

  val beangle_notify = "org.beangle.notify" % "beangle-notify" % "0.1.28"
  val beangle_she = "org.beangle.she" % "beangle-she" % "0.0.21"
  val beangle_cron = "org.beangle.cron" % "beangle-cron" % "0.0.8"

  var freemarker = "org.freemarker" % "freemarker" % "2.3.35"
  val protobuf = "com.google.protobuf" % "protobuf-java" % "4.36.2"

  val scalatest = "org.scalatest" %% "scalatest" % "3.2.20" % "test"
  val servletapi = "jakarta.servlet" % "jakarta.servlet-api" % "6.1.0"
  val caffeine = "com.github.ben-manes.caffeine" % "caffeine" % "3.3.1"
  val caffeine_jcache = ("com.github.ben-manes.caffeine" % "jcache" % "3.3.1").exclude("org.osgi" % "org.osgi.service.component.annotations").exclude("javax.inject" % "javax.inject")
  val hibernate_core = "org.beangle.hibernate" % "beangle-hibernate-core" % "7.4.17.Final"
  val hibernate_jcache = ("org.hibernate.orm" % "hibernate-jcache" % "7.4.17.Final").exclude("org.hibernate.orm" % "hibernate-core")
  val logback_classic = "ch.qos.logback" % "logback-classic" % "1.6.8"
  val logback_core = "ch.qos.logback" % "logback-core" % "1.6.8"
}
