.class public final LK1/c;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LK1/h;

.field public e:LP1/i;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:LE2/w;

.field public i:LE2/w;

.field public j:LE2/w;

.field public k:LE2/w;

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LK1/h;

.field public n:I


# direct methods
.method public constructor <init>(LK1/h;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LK1/c;->m:LK1/h;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LK1/c;->l:Ljava/lang/Object;

    iget p1, p0, LK1/c;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LK1/c;->n:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    iget-object v0, p0, LK1/c;->m:LK1/h;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LK1/h;->b(LK1/h;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
