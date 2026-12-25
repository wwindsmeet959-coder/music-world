.class public final Lw/h;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lw/i;

.field public final synthetic f:Lu0/Z;

.field public final synthetic g:LE2/m;

.field public final synthetic h:Lh3/e;


# direct methods
.method public constructor <init>(Lw/i;Lu0/Z;LD2/a;Lh3/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lw/h;->e:Lw/i;

    iput-object p2, p0, Lw/h;->f:Lu0/Z;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lw/h;->g:LE2/m;

    iput-object p4, p0, Lw/h;->h:Lh3/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lw/h;

    iget-object v3, p0, Lw/h;->g:LE2/m;

    iget-object v4, p0, Lw/h;->h:Lh3/e;

    iget-object v2, p0, Lw/h;->f:Lu0/Z;

    iget-object v1, p0, Lw/h;->e:Lw/i;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lw/h;-><init>(Lw/i;Lu0/Z;LD2/a;Lh3/e;Lu2/d;)V

    iput-object p1, v6, Lw/h;->d:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lw/h;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lw/h;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lw/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lw/h;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v0, Lw/f;

    iget-object v1, p0, Lw/h;->f:Lu0/Z;

    iget-object v2, p0, Lw/h;->g:LE2/m;

    iget-object v3, p0, Lw/h;->e:Lw/i;

    const/4 v4, 0x0

    invoke-direct {v0, v3, v1, v2, v4}, Lw/f;-><init>(Lw/i;Lu0/Z;LD2/a;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v4, v4, v0, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v0, Lw/g;

    iget-object v2, p0, Lw/h;->h:Lh3/e;

    invoke-direct {v0, v3, v2, v4}, Lw/g;-><init>(Lw/i;Lh3/e;Lu2/d;)V

    invoke-static {p1, v4, v4, v0, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    return-object p1
.end method
