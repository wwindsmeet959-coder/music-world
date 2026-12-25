.class public final Lr/D0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lr/W;


# direct methods
.method public constructor <init>(Lr/W;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/D0;->d:Lr/W;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lr/D0;

    iget-object v0, p0, Lr/D0;->d:Lr/W;

    invoke-direct {p1, v0, p2}, Lr/D0;-><init>(Lr/W;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/D0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/D0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/D0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/D0;->d:Lr/W;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lr/W;->e:Z

    const/4 v0, 0x0

    iget-object p1, p1, Lr/W;->g:LY2/c;

    invoke-virtual {p1, v0}, LY2/c;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
