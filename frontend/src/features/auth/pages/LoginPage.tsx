import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import * as z from 'zod';
import { motion } from 'framer-motion';
import { User, Lock, ArrowRight, ShieldCheck } from 'lucide-react';
import { Button } from '@/components/ui/Button';
import { Input } from '@/components/ui/Input';
import { authService } from '@/services/authService';

const loginSchema = z.object({
  identifier: z.string().min(3, 'Tên đăng nhập hoặc Email phải ít nhất 3 ký tự'),
  password: z.string().min(1, 'Vui lòng nhập mật khẩu'),
});

type LoginFormValues = z.infer<typeof loginSchema>;

export default function LoginPage() {
  const navigate = useNavigate();
  const [error, setError] = useState<string | null>(null);
  const [isLoading, setIsLoading] = useState(false);

  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<LoginFormValues>({
    resolver: zodResolver(loginSchema),
  });

  const onSubmit = async (data: LoginFormValues) => {
    setIsLoading(true);
    setError(null);
    try {
      await authService.login(data.identifier, data.password);
      navigate('/');
    } catch (err: any) {
      setError(err.response?.data?.message || 'Thông tin đăng nhập không chính xác');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center p-4">
      <div className="w-full max-w-[450px]">
        {/* Animated Brand Header */}
        <motion.div 
          initial={{ opacity: 0, y: -20 }}
          animate={{ opacity: 1, y: 0 }}
          className="text-center mb-8"
        >
          <div className="inline-flex items-center justify-center w-16 h-16 rounded-2xl bg-foreground mb-6 shadow-[0_0_30px_rgba(0,0,0,0.2)]">
            <ShieldCheck className="w-8 h-8 text-background" />
          </div>
          <h1 className="text-4xl font-bold text-foreground mb-2 tracking-tight">Chào mừng trở lại</h1>
          <p className="text-foreground/40 font-medium">Hệ thống Quản lý Giáo dục EduSys</p>
        </motion.div>

        {/* Login Form Container */}
        <motion.div
          initial={{ opacity: 0, scale: 0.95 }}
          animate={{ opacity: 1, scale: 1 }}
          transition={{ delay: 0.1 }}
          className="glass-morphism p-8 space-y-6"
        >
          <form onSubmit={handleSubmit(onSubmit)} className="space-y-5">
            <div className="space-y-4">
              <div className="relative">
                <User className="absolute left-4 top-3.5 h-5 w-5 text-foreground/30" />
                <Input
                  placeholder="Email, Mã SV hoặc Mã NV"
                  className="pl-12"
                  error={errors.identifier?.message}
                  {...register('identifier')}
                />
              </div>

              <div className="relative">
                <Lock className="absolute left-4 top-3.5 h-5 w-5 text-foreground/30" />
                <Input
                  type="password"
                  placeholder="Mật khẩu"
                  className="pl-12"
                  error={errors.password?.message}
                  {...register('password')}
                />
              </div>
            </div>

            {error && (
              <motion.div 
                initial={{ opacity: 0, x: -10 }}
                animate={{ opacity: 1, x: 0 }}
                className="p-3 rounded-xl bg-red-500/10 border border-red-500/20 text-red-400 text-sm font-medium"
              >
                {error}
              </motion.div>
            )}

            <div className="flex items-center justify-between px-1">
              <label className="flex items-center space-x-2 cursor-pointer group">
                <input type="checkbox" className="w-4 h-4 rounded border-foreground/20 bg-foreground/5 checked:bg-foreground checked:border-transparent transition-all" />
                <span className="text-sm text-foreground/40 group-hover:text-foreground/60 transition-colors">Ghi nhớ</span>
              </label>
              <Link to="/forgot-password" title="Quên mật khẩu" className="text-sm font-semibold text-foreground/40 hover:text-foreground transition-colors">
                Quên mật khẩu?
              </Link>
            </div>

            <Button
              type="submit"
              className="w-full h-12 group"
              isLoading={isLoading}
            >
              Đăng nhập
              <ArrowRight className="ml-2 w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </Button>
          </form>
        </motion.div>

        <motion.p 
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ delay: 0.3 }}
          className="text-center mt-8 text-foreground/30 text-sm"
        >
          Bạn không có tài khoản? <span className="text-foreground/60 font-semibold cursor-pointer hover:text-foreground transition-colors">Liên hệ quản trị viên</span>
        </motion.p>
      </div>
    </div>
  );
}
