import http from 'k6/http';
import { sleep } from 'k6';

export const options = {
  stages: [
    { duration: '1m', target: 5 },
    { duration: '2m', target: 30 },
    { duration: '2m', target: 80 },
    { duration: '2m', target: 120 },
    { duration: '2m', target: 30 },
    { duration: '1m', target: 5 },
  ],
};

export default function () {
  http.get('http://observability-stack:8080/api/test');
  sleep(0.2);
}