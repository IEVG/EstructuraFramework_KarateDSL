function fn() {
    karate.configure('connectTimeout', 5000);
    karate.configure('readTimeout', 5000);

    karate.log('******* KARATE CONFIG LOGGED ********')
    var env = karate.env || 'qa';
    var config = karate.read('classpath:config/environment/' + env + '.js');

    config.usersBaseUrl = config.baseUrl + '/users';
    config.photosBaseUrl = config.baseUrl + '/photos';

    karate.log('Environment', env);
    karate.log('USER Url: ', config.usersBaseUrl);
    karate.log('PHOTOS Url: ', config.photosBaseUrl);

    return config;
}