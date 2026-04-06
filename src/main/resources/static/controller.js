app.controller("MainController", function($scope, $http) {

    $scope.page = {};

    $scope.loadHome = function() {
        $http.get("/api/home")
            .then(function(response) {
                $scope.page = response.data;
            }, function(error) {
                alert("Error loading home page");
            });
    };

    $scope.loadContact = function() {
        $http.get("/api/contact")
            .then(function(response) {
                $scope.page = response.data;
            }, function(error) {
                alert("Error loading contact page");
            });
    };

});