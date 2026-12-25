.class public final LJ/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/A0;


# instance fields
.field public final d:LD2/e;

.field public final e:LV2/c;

.field public f:LQ2/B;


# direct methods
.method public constructor <init>(Lu2/i;LD2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ/T;->d:LD2/e;

    invoke-static {p1}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object p1

    iput-object p1, p0, LJ/T;->e:LV2/c;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, LJ/T;->f:LQ2/B;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v2, Ljava/util/concurrent/CancellationException;

    const-string v3, "Old job was still running!"

    invoke-direct {v2, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    invoke-virtual {v0, v2}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const/4 v0, 0x3

    iget-object v2, p0, LJ/T;->d:LD2/e;

    iget-object v3, p0, LJ/T;->e:LV2/c;

    invoke-static {v3, v1, v1, v2, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v0

    iput-object v0, p0, LJ/T;->f:LQ2/B;

    return-void
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, LJ/T;->f:LQ2/B;

    if-eqz v0, :cond_0

    new-instance v1, LJ/V;

    invoke-direct {v1}, LJ/V;-><init>()V

    invoke-virtual {v0, v1}, LQ2/f0;->s(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJ/T;->f:LQ2/B;

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LJ/T;->f:LQ2/B;

    if-eqz v0, :cond_0

    new-instance v1, LJ/V;

    invoke-direct {v1}, LJ/V;-><init>()V

    invoke-virtual {v0, v1}, LQ2/f0;->s(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LJ/T;->f:LQ2/B;

    return-void
.end method
