.class public final Ly/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LD0/g;

.field public final b:LD0/J;

.field public final c:I

.field public final d:I

.field public final e:Z

.field public final f:I

.field public final g:LP0/b;

.field public final h:LI0/k;

.field public final i:Ljava/util/List;

.field public j:LD0/p;

.field public k:LP0/k;


# direct methods
.method public constructor <init>(LD0/g;LD0/J;IIZILP0/b;LI0/k;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/l0;->a:LD0/g;

    iput-object p2, p0, Ly/l0;->b:LD0/J;

    iput p3, p0, Ly/l0;->c:I

    iput p4, p0, Ly/l0;->d:I

    iput-boolean p5, p0, Ly/l0;->e:Z

    iput p6, p0, Ly/l0;->f:I

    iput-object p7, p0, Ly/l0;->g:LP0/b;

    iput-object p8, p0, Ly/l0;->h:LI0/k;

    iput-object p9, p0, Ly/l0;->i:Ljava/util/List;

    if-lez p3, :cond_2

    if-lez p4, :cond_1

    if-gt p4, p3, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "minLines greater than maxLines"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "no minLines"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "no maxLines"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(LP0/k;)V
    .locals 7

    iget-object v0, p0, Ly/l0;->j:LD0/p;

    if-eqz v0, :cond_0

    iget-object v1, p0, Ly/l0;->k:LP0/k;

    if-ne p1, v1, :cond_0

    invoke-virtual {v0}, LD0/p;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iput-object p1, p0, Ly/l0;->k:LP0/k;

    iget-object v0, p0, Ly/l0;->b:LD0/J;

    invoke-static {v0, p1}, Lp3/d;->O(LD0/J;LP0/k;)LD0/J;

    move-result-object v3

    new-instance v0, LD0/p;

    iget-object v2, p0, Ly/l0;->a:LD0/g;

    iget-object v4, p0, Ly/l0;->i:Ljava/util/List;

    iget-object v5, p0, Ly/l0;->g:LP0/b;

    iget-object v6, p0, Ly/l0;->h:LI0/k;

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, LD0/p;-><init>(LD0/g;LD0/J;Ljava/util/List;LP0/b;LI0/k;)V

    :cond_1
    iput-object v0, p0, Ly/l0;->j:LD0/p;

    return-void
.end method
