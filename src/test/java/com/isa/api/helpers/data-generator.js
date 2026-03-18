function generateUser() {
    var id = Math.floor(Math.random() * 10000);
//    var Faker = Java.type('net.datafaker.Faker');
//    var faker = new Faker();
    return {
        name: "user" + id,
        username: "user" + id,
        email: "user" + id + "@mail.com"
    }
//    return {
//        name: faker.name().username(),
//        username: "user" + id,
//        email: "user" + id + "@mail.com"
//    }
}