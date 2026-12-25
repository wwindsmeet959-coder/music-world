.class public final Ly/m;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LD0/g;

.field public final synthetic f:LV/q;

.field public final synthetic g:LD0/J;

.field public final synthetic h:LD2/c;

.field public final synthetic i:I

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/util/Map;

.field public final synthetic n:LA/G;

.field public final synthetic o:I


# direct methods
.method public constructor <init>(LD0/g;LV/q;LD0/J;LD2/c;IZIILjava/util/Map;LA/G;I)V
    .locals 0

    iput-object p1, p0, Ly/m;->e:LD0/g;

    iput-object p2, p0, Ly/m;->f:LV/q;

    iput-object p3, p0, Ly/m;->g:LD0/J;

    iput-object p4, p0, Ly/m;->h:LD2/c;

    iput p5, p0, Ly/m;->i:I

    iput-boolean p6, p0, Ly/m;->j:Z

    iput p7, p0, Ly/m;->k:I

    iput p8, p0, Ly/m;->l:I

    iput-object p9, p0, Ly/m;->m:Ljava/util/Map;

    iput-object p10, p0, Ly/m;->n:LA/G;

    iput p11, p0, Ly/m;->o:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ly/m;->o:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object v0, p0, Ly/m;->e:LD0/g;

    iget v6, p0, Ly/m;->k:I

    iget v7, p0, Ly/m;->l:I

    iget-object v1, p0, Ly/m;->f:LV/q;

    iget-object v2, p0, Ly/m;->g:LD0/J;

    iget-object v3, p0, Ly/m;->h:LD2/c;

    iget v4, p0, Ly/m;->i:I

    iget-boolean v5, p0, Ly/m;->j:Z

    iget-object v8, p0, Ly/m;->m:Ljava/util/Map;

    iget-object v9, p0, Ly/m;->n:LA/G;

    invoke-static/range {v0 .. v11}, Ly/X;->a(LD0/g;LV/q;LD0/J;LD2/c;IZIILjava/util/Map;LA/G;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
