function generateUser() {
    var id = Math.floor(Math.random() * 10000);
    return {
        name: "user" + id,
        username: "user" + id,
        email: "user" + id + "@mail.com"
    }
}