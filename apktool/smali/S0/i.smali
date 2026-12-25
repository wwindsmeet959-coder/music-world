.class public final LS0/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LS0/w;

.field public final synthetic f:LD2/a;

.field public final synthetic g:LS0/x;

.field public final synthetic h:LR/a;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LS0/w;LD2/a;LS0/x;LR/a;II)V
    .locals 0

    iput-object p1, p0, LS0/i;->e:LS0/w;

    iput-object p2, p0, LS0/i;->f:LD2/a;

    iput-object p3, p0, LS0/i;->g:LS0/x;

    iput-object p4, p0, LS0/i;->h:LR/a;

    iput p5, p0, LS0/i;->i:I

    iput p6, p0, LS0/i;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LS0/i;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object v3, p0, LS0/i;->h:LR/a;

    iget-object v1, p0, LS0/i;->f:LD2/a;

    iget v6, p0, LS0/i;->j:I

    iget-object v0, p0, LS0/i;->e:LS0/w;

    iget-object v2, p0, LS0/i;->g:LS0/x;

    invoke-static/range {v0 .. v6}, LS0/k;->a(LS0/w;LD2/a;LS0/x;LR/a;LJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
