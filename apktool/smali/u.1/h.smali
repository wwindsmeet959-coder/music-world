.class public final Lu/h;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Lu/i;

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Lu/i;ILjava/lang/Object;I)V
    .locals 0

    iput-object p1, p0, Lu/h;->e:Lu/i;

    iput p2, p0, Lu/h;->f:I

    iput-object p3, p0, Lu/h;->g:Ljava/lang/Object;

    iput p4, p0, Lu/h;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Lu/h;->h:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget v0, p0, Lu/h;->f:I

    iget-object v1, p0, Lu/h;->g:Ljava/lang/Object;

    iget-object v2, p0, Lu/h;->e:Lu/i;

    invoke-virtual {v2, v0, v1, p1, p2}, Lu/i;->a(ILjava/lang/Object;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
