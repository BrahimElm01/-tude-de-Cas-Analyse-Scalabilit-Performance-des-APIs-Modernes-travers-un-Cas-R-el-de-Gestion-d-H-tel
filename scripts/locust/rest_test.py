from locust import HttpUser, task, between
import json
import random

class ReservationUser(HttpUser):
    wait_time = between(1, 3)
    
    def on_start(self):
        """Called when a simulated user starts"""
        self.client.verify = False
    
    @task(3)
    def create_reservation(self):
        """Test CREATE operation"""
        payload = {
            "clientId": 1,
            "chambreId": 1,
            "dateDebut": "2024-01-01",
            "dateFin": "2024-01-05",
            "preferences": "Test preferences"
        }
        headers = {"Content-Type": "application/json"}
        response = self.client.post(
            "/api/rest/reservations",
            json=payload,
            headers=headers,
            name="Create Reservation"
        )
        if response.status_code == 201:
            self.reservation_id = response.json().get("id")
    
    @task(2)
    def get_reservation(self):
        """Test GET operation"""
        if hasattr(self, 'reservation_id'):
            self.client.get(
                f"/api/rest/reservations/{self.reservation_id}",
                name="Get Reservation"
            )
        else:
            # Get a random reservation
            self.client.get(
                "/api/rest/reservations/1",
                name="Get Reservation"
            )
    
    @task(2)
    def get_all_reservations(self):
        """Test GET all reservations"""
        self.client.get(
            "/api/rest/reservations",
            name="Get All Reservations"
        )
    
    @task(1)
    def update_reservation(self):
        """Test UPDATE operation"""
        if hasattr(self, 'reservation_id'):
            payload = {
                "clientId": 1,
                "chambreId": 1,
                "dateDebut": "2024-01-02",
                "dateFin": "2024-01-06",
                "preferences": "Updated preferences"
            }
            headers = {"Content-Type": "application/json"}
            self.client.put(
                f"/api/rest/reservations/{self.reservation_id}",
                json=payload,
                headers=headers,
                name="Update Reservation"
            )
    
    @task(1)
    def delete_reservation(self):
        """Test DELETE operation"""
        if hasattr(self, 'reservation_id'):
            self.client.delete(
                f"/api/rest/reservations/{self.reservation_id}",
                name="Delete Reservation"
            )

