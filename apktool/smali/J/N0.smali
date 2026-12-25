.class public abstract synthetic LJ/N0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LI0/h;

.field public static final b:LI0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LI0/h;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LI0/h;-><init>(I)V

    sput-object v0, LJ/N0;->a:LI0/h;

    new-instance v0, LI0/h;

    invoke-direct {v0, v1}, LI0/h;-><init>(I)V

    sput-object v0, LJ/N0;->b:LI0/h;

    return-void
.end method
