.class public final Lt/F;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:Lt/e;

.field public final synthetic g:Lt/g;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Lt/O;

.field public final synthetic k:LR/a;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public constructor <init>(LV/q;Lt/e;Lt/g;IILt/O;LR/a;II)V
    .locals 0

    iput-object p1, p0, Lt/F;->e:LV/q;

    iput-object p2, p0, Lt/F;->f:Lt/e;

    iput-object p3, p0, Lt/F;->g:Lt/g;

    iput p4, p0, Lt/F;->h:I

    iput p5, p0, Lt/F;->i:I

    iput-object p6, p0, Lt/F;->j:Lt/O;

    iput-object p7, p0, Lt/F;->k:LR/a;

    iput p8, p0, Lt/F;->l:I

    iput p9, p0, Lt/F;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lt/F;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object v6, p0, Lt/F;->k:LR/a;

    iget v4, p0, Lt/F;->i:I

    iget v9, p0, Lt/F;->m:I

    iget-object v0, p0, Lt/F;->e:LV/q;

    iget-object v1, p0, Lt/F;->f:Lt/e;

    iget-object v2, p0, Lt/F;->g:Lt/g;

    iget v3, p0, Lt/F;->h:I

    iget-object v5, p0, Lt/F;->j:Lt/O;

    invoke-static/range {v0 .. v9}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
