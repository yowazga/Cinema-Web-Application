# Railway Deployment Guide

This guide will help you deploy your Cinema Web Application to Railway.

## 🚀 Quick Deployment Steps

### 1. Prerequisites
- GitHub account with your repository
- Railway account (free at [railway.app](https://railway.app))

### 2. Deploy to Railway

1. **Go to Railway Dashboard**
   - Visit [railway.app](https://railway.app)
   - Sign up/Login with your GitHub account

2. **Create New Project**
   - Click "New Project"
   - Select "Deploy from GitHub repo"
   - Choose your `Cinema-Web-Application` repository

3. **Configure Environment Variables**
   Add these environment variables in Railway dashboard:
   ```
   JDBC_URL=jdbc:postgresql://your-railway-postgres-url/database
   JDBC_USERNAME=your-postgres-username
   JDBC_PASSWORD=your-postgres-password
   JDBC_DRIVER=org.postgresql.Driver
   STORAGE_PATH=/tmp/images
   ```

4. **Add PostgreSQL Database**
   - In your Railway project, click "New"
   - Select "Database" → "PostgreSQL"
   - Railway will automatically provide connection details

5. **Update Database URL**
   - Copy the PostgreSQL connection URL from Railway
   - Update the `JDBC_URL` environment variable

6. **Deploy**
   - Railway will automatically build and deploy your app
   - The build process uses the `nixpacks.toml` configuration

## 🔧 Configuration Files

### nixpacks.toml
- Specifies Java 17 and Maven build process
- Configures the startup command

### Procfile
- Alternative deployment method
- Specifies the web process

### EmbeddedTomcatServer.java
- Main class that starts embedded Tomcat
- Reads PORT environment variable from Railway

## 📊 Monitoring

- **Logs**: View in Railway dashboard
- **Metrics**: CPU, memory usage
- **Health Checks**: Automatic restart on failure

## 🔍 Troubleshooting

### Common Issues:

1. **Build Fails**
   - Check Java version compatibility
   - Verify Maven dependencies

2. **Database Connection**
   - Ensure PostgreSQL is added to project
   - Verify environment variables

3. **Port Issues**
   - Railway automatically sets PORT environment variable
   - App reads this in EmbeddedTomcatServer.java

### Debug Commands:
```bash
# Check logs
railway logs

# Check status
railway status

# View environment variables
railway variables
```

## 🌐 Access Your App

Once deployed, Railway will provide a URL like:
`https://your-app-name.railway.app`

## 💰 Free Tier Limits

- **$5 credit monthly** (usually enough for small apps)
- **Automatic scaling** based on usage
- **PostgreSQL database** included
- **Custom domains** supported

## 🔄 Continuous Deployment

Railway automatically redeploys when you push to GitHub:
1. Make changes to your code
2. Push to GitHub
3. Railway automatically rebuilds and deploys

## 📝 Notes

- The app uses embedded Tomcat for Railway compatibility
- Database connection uses Railway's PostgreSQL service
- File uploads are stored in `/tmp` (temporary storage)
- For production, consider using Railway's file storage service 