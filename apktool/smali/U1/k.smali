.class public final LU1/k;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:LU1/l;


# direct methods
.method public constructor <init>(LU1/l;)V
    .locals 0

    iput-object p1, p0, LU1/k;->a:LU1/l;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    iget-object p1, p0, LU1/k;->a:LU1/l;

    invoke-virtual {p1}, LU1/l;->a()LU1/a;

    move-result-object p2

    iget-object p1, p1, LU1/l;->d:LT2/Q;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method
