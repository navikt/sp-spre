plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spre.oppgaver.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.flyway.database.postgresql)
    implementation(libs.kotliquery)

    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.tbd.libs.postgres.testdatabaser)
}
