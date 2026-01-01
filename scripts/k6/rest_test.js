import http from 'k6/http';
import { check, sleep } from 'k6';
import { Rate } from 'k6/metrics';

const errorRate = new Rate('errors');

export const options = {
  stages: [
    { duration: '30s', target: 10 },
    { duration: '1m', target: 100 },
    { duration: '2m', target: 500 },
    { duration: '1m', target: 1000 },
    { duration: '30s', target: 0 },
  ],
  thresholds: {
    http_req_duration: ['p(95)<500', 'p(99)<1000'],
    errors: ['rate<0.1'],
  },
};

const BASE_URL = __ENV.BASE_URL || 'http://localhost:8080';

function generatePayload(size) {
  const basePayload = {
    clientId: 1,
    chambreId: 1,
    dateDebut: '2024-01-01',
    dateFin: '2024-01-05',
    preferences: ''
  };
  
  if (size === 'small') {
    basePayload.preferences = 'Test preferences';
  } else if (size === 'medium') {
    basePayload.preferences = 'A'.repeat(10000);
  } else if (size === 'large') {
    basePayload.preferences = 'A'.repeat(100000);
  }
  
  return JSON.stringify(basePayload);
}

export default function () {
  const payload = generatePayload('small');
  
  const params = {
    headers: {
      'Content-Type': 'application/json',
    },
  };
  
  // Create Reservation
  const createRes = http.post(`${BASE_URL}/api/rest/reservations`, payload, params);
  const createSuccess = check(createRes, {
    'create status is 201': (r) => r.status === 201,
  });
  errorRate.add(!createSuccess);
  
  if (createRes.status === 201) {
    const reservationId = JSON.parse(createRes.body).id;
    
    // Get Reservation
    const getRes = http.get(`${BASE_URL}/api/rest/reservations/${reservationId}`);
    check(getRes, {
      'get status is 200': (r) => r.status === 200,
    });
    
    // Update Reservation
    const updatePayload = JSON.stringify({
      clientId: 1,
      chambreId: 1,
      dateDebut: '2024-01-02',
      dateFin: '2024-01-06',
      preferences: 'Updated preferences'
    });
    const updateRes = http.put(`${BASE_URL}/api/rest/reservations/${reservationId}`, updatePayload, params);
    check(updateRes, {
      'update status is 200': (r) => r.status === 200,
    });
    
    // Delete Reservation
    const deleteRes = http.del(`${BASE_URL}/api/rest/reservations/${reservationId}`);
    check(deleteRes, {
      'delete status is 204': (r) => r.status === 204,
    });
  }
  
  sleep(1);
}

