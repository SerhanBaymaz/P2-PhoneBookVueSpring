export interface PhoneBookEntry {
  id?: number;
  name: string;
  surname: string;
  age?: number;
  email?: string;
  phoneNumber: string;
}

export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
  timestamp: string;
}
