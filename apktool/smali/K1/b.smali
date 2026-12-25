.class public final LK1/b;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LK1/h;

.field public e:LJ1/m;

.field public f:LF1/b;

.field public g:LP1/i;

.field public h:Ljava/lang/Object;

.field public i:LP1/m;

.field public j:LF1/c;

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LK1/h;

.field public n:I


# direct methods
.method public constructor <init>(LK1/h;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LK1/b;->m:LK1/h;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, LK1/b;->l:Ljava/lang/Object;

    iget p1, p0, LK1/b;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LK1/b;->n:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LK1/b;->m:LK1/h;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v7, p0

    invoke-static/range {v0 .. v7}, LK1/h;->a(LK1/h;LJ1/m;LF1/b;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
