function fn() {

    var connectTimeout = karate.properties['connectTimeout'] || 30000;
    karate.configure('connectTimeout', connectTimeout);
    karate.configure('readTimeout', connectTimeout);
    karate.configure('ssl', true);

    var urlBase = 'https://petstore.swagger.io/v2';
    var createUser = '/user';

    return {
        api: {
            urlBase: urlBase,
            createUser: createUser
        }
    };
}
