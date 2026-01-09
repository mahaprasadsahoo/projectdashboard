angular.module('myApp')
	.controller('ProjectsController', function($scope, $http) {
            const apiUrl = "http://localhost:8080/api/projects";

            $scope.projects = [];
            $scope.project = {};
            $scope.showModal = false;
            $scope.statusOptions = ["Hold", "Running", "Closed", "Pending"];
            // Check if user has ADMIN role from JWT stored in localStorage
		    // Parse roles from localStorage
			let storedRoles = JSON.parse(localStorage.getItem('roles') || '[]');
			
			// Determine if user is admin
			$scope.isAdmin = storedRoles.includes('ROLE_ADMIN');

            $scope.loadProjects = function() {
                $http.get(apiUrl).then(response => {
                    $scope.projects = response.data;
                });
            };

            $scope.saveProject = function() {
				$scope.project.update_date = new Date();
                if ($scope.project.id) {
                    $http.put(apiUrl + '/' + $scope.project.id, $scope.project).then(() => {
                        $scope.project = {};
                        $scope.showModal = false;
                        $scope.loadProjects();
                    });
                } else {
                    $http.post(apiUrl, $scope.project).then(() => {
                        $scope.project = {};
                        $scope.showModal = false;
                        $scope.loadProjects();
                    });
                }
            };

            $scope.openModal = function(p = {}) {
				
                $scope.project = angular.copy(p);
                 // Convert string dates to Date objects for binding in <input type="date">
				    if ($scope.project.create_date) {
				        $scope.project.create_date = new Date($scope.project.create_date);
				    }
				    if ($scope.project.end_date) {
				        $scope.project.end_date = new Date($scope.project.end_date);
				    }
                $scope.showModal = true;
            };

            $scope.closeModal = function() {
                $scope.project = {};
                $scope.showModal = false;
            };

            $scope.deleteProject = function(id) {
                if (confirm("Are you sure you want to delete this project?")) {
                    $http.delete(apiUrl + '/' + id).then(() => {
                        $scope.loadProjects();
                    });
                }
            };

            $scope.loadProjects();
        });