.class public final LY2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/f;
.implements LQ2/u0;


# instance fields
.field public final d:LQ2/h;

.field public final e:Ljava/lang/Object;

.field public final synthetic f:LY2/c;


# direct methods
.method public constructor <init>(LY2/c;LQ2/h;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY2/b;->f:LY2/c;

    iput-object p2, p0, LY2/b;->d:LQ2/h;

    iput-object p3, p0, LY2/b;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LV2/s;I)V
    .locals 1

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    invoke-virtual {v0, p1, p2}, LQ2/h;->a(LV2/s;I)V

    return-void
.end method

.method public final d(Ljava/lang/Object;LD2/f;)LV2/u;
    .locals 2

    check-cast p1, Lq2/y;

    new-instance p2, LS2/b;

    iget-object v0, p0, LY2/b;->f:LY2/c;

    const/4 v1, 0x1

    invoke-direct {p2, v0, p0, v1}, LS2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v1, p0, LY2/b;->d:LQ2/h;

    invoke-virtual {v1, p1, p2}, LQ2/h;->d(Ljava/lang/Object;LD2/f;)LV2/u;

    move-result-object p1

    if-eqz p1, :cond_0

    sget-object p2, LY2/c;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v1, p0, LY2/b;->e:Ljava/lang/Object;

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method public final e(Ljava/lang/Object;LD2/f;)V
    .locals 4

    sget-object p1, Lq2/y;->a:Lq2/y;

    sget-object p2, LY2/c;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v0, p0, LY2/b;->f:LY2/c;

    iget-object v1, p0, LY2/b;->e:Ljava/lang/Object;

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, LR2/c;

    const/16 v1, 0x9

    invoke-direct {p2, v0, p0, v1}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    iget v1, v0, LQ2/E;->f:I

    new-instance v2, LQ2/g;

    const/4 v3, 0x0

    invoke-direct {v2, v3, p2}, LQ2/g;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, p1, v1, v2}, LQ2/h;->A(Ljava/lang/Object;ILD2/f;)V

    return-void
.end method

.method public final getContext()Lu2/i;
    .locals 1

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    iget-object v0, v0, LQ2/h;->h:Lu2/i;

    return-object v0
.end method

.method public final h(Ljava/lang/Throwable;)Z
    .locals 1

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->h(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LY2/b;->d:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->v(Ljava/lang/Object;)V

    return-void
.end method
