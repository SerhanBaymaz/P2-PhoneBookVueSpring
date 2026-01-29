import axios from "axios";
import type { PhoneBookEntry, ApiResponse } from "../types/PhoneBookEntry";

const API_BASE_URL =
  import.meta.env.VITE_API_URL || "http://localhost:8080/api";

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

export const phoneBookApi = {
  // Add a new record
  async addEntry(entry: PhoneBookEntry): Promise<ApiResponse<PhoneBookEntry>> {
    const response = await api.post<ApiResponse<PhoneBookEntry>>(
      "/entity/add",
      entry,
    );
    return response.data;
  },

  // Delete by name
  async deleteByName(name: string): Promise<ApiResponse<void>> {
    const response = await api.delete<ApiResponse<void>>(
      `/entity/delete/${encodeURIComponent(name)}`,
    );
    return response.data;
  },

  // Delete by phone number
  async deleteByPhone(phoneNumber: string): Promise<ApiResponse<void>> {
    const response = await api.delete<ApiResponse<void>>(
      `/entity/delete/phone/${encodeURIComponent(phoneNumber)}`,
    );
    return response.data;
  },

  // Get all entries
  async getAllEntries(): Promise<ApiResponse<PhoneBookEntry[]>> {
    const response =
      await api.get<ApiResponse<PhoneBookEntry[]>>("/entity/list");
    return response.data;
  },

  // Search by name
  async searchByName(name: string): Promise<ApiResponse<PhoneBookEntry[]>> {
    const response = await api.get<ApiResponse<PhoneBookEntry[]>>(
      `/entity/search/${encodeURIComponent(name)}`,
    );
    return response.data;
  },

  // Search by name or phone
  async searchByQuery(query: string): Promise<ApiResponse<PhoneBookEntry[]>> {
    const response = await api.get<ApiResponse<PhoneBookEntry[]>>(
      "/entity/search",
      {
        params: { query },
      },
    );
    return response.data;
  },

  // Update entry
  async updateEntry(
    id: number,
    entry: PhoneBookEntry,
  ): Promise<ApiResponse<PhoneBookEntry>> {
    const response = await api.put<ApiResponse<PhoneBookEntry>>(
      `/entity/${id}`,
      entry,
    );
    return response.data;
  },

  // Delete by ID
  async deleteById(id: number): Promise<ApiResponse<void>> {
    const response = await api.delete<ApiResponse<void>>(`/entity/${id}`);
    return response.data;
  },
};
