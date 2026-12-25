.class public final Lh1/p;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LQ2/B;


# direct methods
.method public constructor <init>(LQ2/B;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/p;->d:LQ2/B;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, Lu2/d;

    new-instance p1, Lh1/p;

    iget-object p2, p0, Lh1/p;->d:LQ2/B;

    invoke-direct {p1, p2, p3}, Lh1/p;-><init>(LQ2/B;Lu2/d;)V

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/p;->d:LQ2/B;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
