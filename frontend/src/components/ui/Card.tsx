import { clsx, type ClassValue } from 'clsx';
import { twMerge } from 'tailwind-merge';
import { type HTMLAttributes, forwardRef } from 'react';

function cn(...inputs: ClassValue[]) {
  return twMerge(clsx(inputs));
}

export const Card = forwardRef<HTMLDivElement, HTMLAttributes<HTMLDivElement>>(
  ({ className, ...props }, ref) => (
    <div ref={ref} className={cn('glass-morphism p-6', className)} {...props} />
  )
);

Card.displayName = 'Card';
