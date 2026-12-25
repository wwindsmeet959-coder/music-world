.class public final Ly/B0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:LA/A;


# instance fields
.field public final a:LJ/f0;

.field public final b:LJ/f0;

.field public c:Lb0/d;

.field public d:J

.field public final e:LJ/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Ly/A0;->e:Ly/A0;

    sget-object v1, Ly/i;->q:Ly/i;

    new-instance v2, LD0/a;

    invoke-direct {v2, v0}, LD0/a;-><init>(LD2/e;)V

    const/4 v0, 0x1

    invoke-static {v0, v1}, LE2/A;->d(ILjava/lang/Object;)V

    sget-object v0, LS/o;->a:LA/A;

    new-instance v0, LA/A;

    const/4 v3, 0x7

    invoke-direct {v0, v2, v1, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sput-object v0, Ly/B0;->f:LA/A;

    return-void
.end method

.method public constructor <init>(Lr/T;F)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p2}, LJ/d;->L(F)LJ/f0;

    move-result-object p2

    iput-object p2, p0, Ly/B0;->a:LJ/f0;

    const/4 p2, 0x0

    invoke-static {p2}, LJ/d;->L(F)LJ/f0;

    move-result-object p2

    iput-object p2, p0, Ly/B0;->b:LJ/f0;

    sget-object p2, Lb0/d;->e:Lb0/d;

    iput-object p2, p0, Ly/B0;->c:Lb0/d;

    sget-wide v0, LD0/I;->b:J

    iput-wide v0, p0, Ly/B0;->d:J

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ly/B0;->e:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(Lr/T;Lb0/d;II)V
    .locals 7

    sub-int/2addr p4, p3

    int-to-float p4, p4

    iget-object v0, p0, Ly/B0;->b:LJ/f0;

    invoke-virtual {v0, p4}, LJ/f0;->i(F)V

    iget-object v0, p0, Ly/B0;->c:Lb0/d;

    iget v1, v0, Lb0/d;->a:F

    iget v2, p2, Lb0/d;->a:F

    cmpg-float v1, v2, v1

    iget-object v3, p0, Ly/B0;->a:LJ/f0;

    const/4 v4, 0x0

    iget v5, p2, Lb0/d;->b:F

    if-nez v1, :cond_0

    iget v0, v0, Lb0/d;->b:F

    cmpg-float v0, v5, v0

    if-nez v0, :cond_0

    goto :goto_4

    :cond_0
    sget-object v0, Lr/T;->d:Lr/T;

    if-ne p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_2

    move v2, v5

    :cond_2
    if-eqz p1, :cond_3

    iget p1, p2, Lb0/d;->d:F

    goto :goto_1

    :cond_3
    iget p1, p2, Lb0/d;->c:F

    :goto_1
    invoke-virtual {v3}, LJ/f0;->f()F

    move-result v0

    int-to-float p3, p3

    add-float v1, v0, p3

    cmpl-float v5, p1, v1

    if-lez v5, :cond_4

    :goto_2
    sub-float/2addr p1, v1

    goto :goto_3

    :cond_4
    cmpg-float v5, v2, v0

    if-gez v5, :cond_5

    sub-float v6, p1, v2

    cmpl-float v6, v6, p3

    if-lez v6, :cond_5

    goto :goto_2

    :cond_5
    if-gez v5, :cond_6

    sub-float/2addr p1, v2

    cmpg-float p1, p1, p3

    if-gtz p1, :cond_6

    sub-float p1, v2, v0

    goto :goto_3

    :cond_6
    move p1, v4

    :goto_3
    invoke-virtual {v3}, LJ/f0;->f()F

    move-result p3

    add-float/2addr p3, p1

    invoke-virtual {v3, p3}, LJ/f0;->i(F)V

    iput-object p2, p0, Ly/B0;->c:Lb0/d;

    :goto_4
    invoke-virtual {v3}, LJ/f0;->f()F

    move-result p1

    invoke-static {p1, v4, p4}, LE1/b;->B(FFF)F

    move-result p1

    invoke-virtual {v3, p1}, LJ/f0;->i(F)V

    return-void
.end method
