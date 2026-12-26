import { render, screen, cleanup } from '@testing-library/react';
import Login from './Login';


afterEach(cleanup);

describe('Login Component Testing', () => {
  test('Should display login heading', () => {
    render(<Login />);
    const heading = screen.getByRole('heading', { name: 'Login' });
    expect(heading).toBeInTheDocument();
  });
});

test('Should display email input field', () => {
    render(<Login />);
    const emailInput = screen.getByPlaceholderText('Enter Email');
    expect(emailInput).toBeInTheDocument();
})

test('Should display password field', () => {
    render(<Login/>);
    const passwordInput = screen.getByPlaceholderText('Enter Password');
    expect(passwordInput).toBeInTheDocument();
});

test('Should display login button', () => {
    render(<Login/>);
    const button = screen.getByRole('button');
    expect(button).toBeInTheDocument();
});

test('Should have correct input types', () => {
    render(<Login/>);
    const emailInput = screen.getByPlaceholderText('Enter Email');
    const passwordInput = screen.getByPlaceholderText('Enter Password');
    expect(emailInput).toHaveAttribute('type', 'email');
    expect(passwordInput).toHaveAttribute('type', 'password');

});