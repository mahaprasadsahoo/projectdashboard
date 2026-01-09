angular.module('DashboardApp', ['ngRoute'])

.config(['$routeProvider', function($routeProvider) {
  $routeProvider
   
    .when('/login', {
      templateUrl: 'index.html',
      controller: 'LoginController'
    })
    .when('/dashboard', {
      templateUrl: 'dashboard.html',
      controller: 'DashboardController',
       data: { roles: ['USER', 'ADMIN', 'MODERATOR'] } // accessible by all
    })
   
    .otherwise({ redirectTo: '/' });
}])
;