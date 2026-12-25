.class public final Lu/k;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Lv/y;

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Lv/y;JII)V
    .locals 0

    iput-object p1, p0, Lu/k;->e:Lv/y;

    iput-wide p2, p0, Lu/k;->f:J

    iput p4, p0, Lu/k;->g:I

    iput p5, p0, Lu/k;->h:I

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, LD2/c;

    iget v0, p0, Lu/k;->g:I

    add-int/2addr p1, v0

    iget-wide v0, p0, Lu/k;->f:J

    invoke-static {p1, v0, v1}, Lp3/l;->A(IJ)I

    move-result p1

    iget v2, p0, Lu/k;->h:I

    add-int/2addr p2, v2

    invoke-static {p2, v0, v1}, Lp3/l;->z(IJ)I

    move-result p2

    sget-object v0, Lr2/u;->d:Lr2/u;

    iget-object v1, p0, Lu/k;->e:Lv/y;

    iget-object v1, v1, Lv/y;->e:Ls0/a0;

    invoke-interface {v1, p1, p2, v0, p3}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
