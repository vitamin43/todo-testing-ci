
import '@testing-library/jest-dom';
import { render, screen, fireEvent, waitFor } from '@testing-library/react';
import Home from '../src/app/page';

describe('Page', () => {
  beforeEach(() => {
    // Simulate an authenticated user
    localStorage.setItem('authToken', 'test-token');

    // Mock backend API requests
    global.fetch = jest.fn().mockImplementation(
      (_url: string, options?: RequestInit) => {
        if (options?.method === 'POST') {
          const task = JSON.parse(options.body as string);

          return Promise.resolve({
            ok: true,
            json: async () => ({
              id: 1,
              ...task
            })
          });
        }

        return Promise.resolve({
          ok: true,
          json: async () => []
        });
      }
    );
  });

  afterEach(() => {
    localStorage.clear();
    jest.restoreAllMocks();
  });

  it('renders a heading', () => {
    render(<Home />);

    expect(
      screen.getByRole('heading', { level: 2 })
    ).toHaveTextContent('To-Do Liste');
  });

  it('adds a new task', async () => {
    render(<Home />);

    fireEvent.change(
      screen.getByPlaceholderText('Add a new task...'),
      { target: { value: 'Kaffee kochen' } }
    );

    fireEvent.change(
      screen.getByPlaceholderText('Description...'),
      { target: { value: 'Mach dir einen Kaffee!' } }
    );

    fireEvent.click(
      screen.getByRole('button', { name: 'Add' })
    );

    await waitFor(() => {
      expect(
        screen.getByText('Kaffee kochen')
      ).toBeInTheDocument();

      expect(
        screen.getByText('Mach dir einen Kaffee!')
      ).toBeInTheDocument();
    });

    expect(global.fetch).toHaveBeenCalledWith(
      'http://localhost:8080/tasks',
      expect.objectContaining({
        method: 'POST'
      })
    );
  });
});
