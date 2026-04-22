import { forwardRef, type InputHTMLAttributes } from 'react';
import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

export interface InputProps extends InputHTMLAttributes<HTMLInputElement> {
  error?: string;
}

const Input = forwardRef<HTMLInputElement, InputProps>(
  ({ className, error, ...props }, ref) => {
    return (
      <div className="w-full space-y-1.5">
        <input
          ref={ref}
          className={cn(
            'flex h-12 w-full rounded-xl border border-foreground/10 bg-foreground/5 px-4 py-2 text-sm text-foreground transition-all duration-300 placeholder:text-foreground/30 focus:border-foreground/20 focus:bg-foreground/10 focus:outline-none focus:ring-2 focus:ring-white/5 disabled:cursor-not-allowed disabled:opacity-50 ring-offset-background',
            error && 'border-red-500/50 focus:border-red-500/50 focus:ring-red-500/10',
            className
          )}
          {...props}
        />
        {error && (
          <p className="text-xs font-medium text-red-400 pl-1">{error}</p>
        )}
      </div>
    );
  }
);

Input.displayName = 'Input';

export { Input };
