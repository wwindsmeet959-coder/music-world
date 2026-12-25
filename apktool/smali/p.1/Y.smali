.class public final Lp/Y;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Lh0/b;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LV/q;

.field public final synthetic h:LV/d;

.field public final synthetic i:Ls0/j;

.field public final synthetic j:F

.field public final synthetic k:Lc0/l;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;I)V
    .locals 0

    iput-object p1, p0, Lp/Y;->e:Lh0/b;

    iput-object p2, p0, Lp/Y;->f:Ljava/lang/String;

    iput-object p3, p0, Lp/Y;->g:LV/q;

    iput-object p4, p0, Lp/Y;->h:LV/d;

    iput-object p5, p0, Lp/Y;->i:Ls0/j;

    iput p6, p0, Lp/Y;->j:F

    iput-object p7, p0, Lp/Y;->k:Lc0/l;

    iput p8, p0, Lp/Y;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lp/Y;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object v3, p0, Lp/Y;->h:LV/d;

    iget-object v4, p0, Lp/Y;->i:Ls0/j;

    iget-object v0, p0, Lp/Y;->e:Lh0/b;

    iget-object v1, p0, Lp/Y;->f:Ljava/lang/String;

    iget-object v2, p0, Lp/Y;->g:LV/q;

    iget v5, p0, Lp/Y;->j:F

    iget-object v6, p0, Lp/Y;->k:Lc0/l;

    invoke-static/range {v0 .. v8}, Lf/b;->a(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
