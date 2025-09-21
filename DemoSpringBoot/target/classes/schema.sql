-- Create Users table
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Users]') AND type in (N'U'))
BEGIN
    CREATE TABLE [dbo].[Users] (
        [user_id] INT IDENTITY(1,1) NOT NULL,
        [username] NVARCHAR(50) NOT NULL,
        [password] NVARCHAR(255) NOT NULL,
        [email] NVARCHAR(100) NOT NULL,
        [fullname] NVARCHAR(100) NULL,
        [phone] NVARCHAR(20) NULL,
        [avatar] NVARCHAR(255) NULL,
        [role] NVARCHAR(20) NOT NULL DEFAULT 'USER',
        [is_active] BIT NOT NULL DEFAULT 1,
        [created_at] DATETIME2(6) NOT NULL DEFAULT GETDATE(),
        [updated_at] DATETIME2(6) NULL,
        CONSTRAINT [PK_Users] PRIMARY KEY CLUSTERED ([user_id] ASC),
        CONSTRAINT [UQ_Users_username] UNIQUE ([username]),
        CONSTRAINT [UQ_Users_email] UNIQUE ([email])
    );
END;
GO

-- Create Videos table
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Videos]') AND type in (N'U'))
BEGIN
    CREATE TABLE [dbo].[Videos] (
        [video_id] INT IDENTITY(1,1) NOT NULL,
        [title] NVARCHAR(255) NOT NULL,
        [description] NVARCHAR(MAX) NULL,
        [video_url] NVARCHAR(500) NOT NULL,
        [thumbnail] NVARCHAR(255) NULL,
        [duration] INT NULL,
        [views] INT NULL DEFAULT 0,
        [likes] INT NULL DEFAULT 0,
        [is_active] BIT NOT NULL DEFAULT 1,
        [created_at] DATETIME2(6) NOT NULL DEFAULT GETDATE(),
        [updated_at] DATETIME2(6) NULL,
        [category_id] INT NOT NULL,
        [user_id] INT NOT NULL,
        CONSTRAINT [PK_Videos] PRIMARY KEY CLUSTERED ([video_id] ASC),
        CONSTRAINT [FK_Videos_Category] FOREIGN KEY ([category_id]) REFERENCES [dbo].[Category] ([cate_id]),
        CONSTRAINT [FK_Videos_Users] FOREIGN KEY ([user_id]) REFERENCES [dbo].[Users] ([user_id])
    );
END;
GO
