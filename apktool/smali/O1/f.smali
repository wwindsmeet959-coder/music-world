.class public final LO1/f;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LI0/h;


# direct methods
.method public constructor <init>(LI0/h;)V
    .locals 0

    iput-object p1, p0, LO1/f;->a:LI0/h;

    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAvailable(Landroid/net/Network;)V
    .locals 2

    iget-object v0, p0, LO1/f;->a:LI0/h;

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, LI0/h;->a(LI0/h;Landroid/net/Network;Z)V

    return-void
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 2

    iget-object v0, p0, LO1/f;->a:LI0/h;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, LI0/h;->a(LI0/h;Landroid/net/Network;Z)V

    return-void
.end method
