import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import * as z from 'zod';
import { motion } from 'framer-motion';
import { Mail, ArrowLeft, Send } from 'lucide-react';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { authService } from '@/services/authService';

const forgotSchema = z.object({
  email: z.string().email('Vui lòng nhập email hợp lệ'),
});

type ForgotFormValues = z.infer<typeof forgotSchema>;

export default function ForgotPasswordPage() {
  const [isSubmitted, setIsSubmitted] = useState(false);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<ForgotFormValues>({
    resolver: zodResolver(forgotSchema),
  });

  const onSubmit = async (data: ForgotFormValues) => {
    setIsLoading(true);
    setError(null);
    try {
      await authService.forgotPassword(data.email);
      setIsSubmitted(true);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Không thể gửi yêu cầu đặt lại mật khẩu');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center p-4">
      <div className="w-full max-w-[450px]">
        <motion.div
          initial={{ opacity: 0, scale: 0.95 }}
          animate={{ opacity: 1, scale: 1 }}
          className="glass-morphism p-8 space-y-6"
        >
          <div className="text-center mb-8">
            <h1 className="text-2xl font-bold text-foreground mb-2">Quên mật khẩu?</h1>
            <p className="text-sm text-foreground/40">Nhập email của bạn để nhận mã khôi phục mật khẩu.</p>
          </div>

          {!isSubmitted ? (
            <form onSubmit={handleSubmit(onSubmit)} className="space-y-6">
              <div className="relative">
                <Mail className="absolute left-4 top-3.5 h-5 w-5 text-foreground/30" />
                <Input
                  placeholder="Nhập email của bạn"
                  className="pl-12"
                  error={errors.email?.message}
                  {...register('email')}
                />
              </div>

              {error && (
                <div className="p-3 rounded-xl bg-red-500/10 border border-red-500/20 text-red-400 text-sm">
                  {error}
                </div>
              )}

              <Button type="submit" className="w-full h-12" isLoading={isLoading}>
                Gửi hướng dẫn
                <Send className="ml-2 w-4 h-4" />
              </Button>
            </form>
          ) : (
            <motion.div 
              initial={{ opacity: 0 }} 
              animate={{ opacity: 1 }}
              className="text-center space-y-6 py-6"
            >
              <div className="w-16 h-16 bg-blue-500/10 rounded-full flex items-center justify-center mx-auto mb-4 border border-blue-500/20">
                <Send className="w-8 h-8 text-blue-400" />
              </div>
              <h3 className="text-lg font-bold text-foreground">Yêu cầu đã được gửi!</h3>
              <p className="text-sm text-foreground/40">
                Vui lòng kiểm tra email của bạn để xem hướng dẫn đặt lại mật khẩu.
              </p>
            </motion.div>
          )}

          <div className="border-t border-foreground/5 pt-6 text-center">
            <Link to="/login" className="inline-flex items-center text-sm font-semibold text-foreground/40 hover:text-foreground transition-colors">
              <ArrowLeft className="mr-2 w-4 h-4" />
              Quay lại đăng nhập
            </Link>
          </div>
        </motion.div>
      </div>
    </div>
  );
}
