.class public abstract LI0/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/A;

.field public static final b:LI0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LA/A;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LA/A;-><init>(I)V

    sput-object v0, LI0/n;->a:LA/A;

    new-instance v0, LI0/h;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LI0/h;-><init>(I)V

    sput-object v0, LI0/n;->b:LI0/h;

    return-void
.end method
