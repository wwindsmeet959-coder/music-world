.class public final Lo/X;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:LE2/w;

.field public final synthetic f:F

.field public final synthetic g:Lo/i;

.field public final synthetic h:Lo/m;

.field public final synthetic i:LD2/c;


# direct methods
.method public constructor <init>(LE2/w;FLo/i;Lo/m;LD2/c;)V
    .locals 0

    iput-object p1, p0, Lo/X;->e:LE2/w;

    iput p2, p0, Lo/X;->f:F

    iput-object p3, p0, Lo/X;->g:Lo/i;

    iput-object p4, p0, Lo/X;->h:Lo/m;

    iput-object p5, p0, Lo/X;->i:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iget-object p1, p0, Lo/X;->e:LE2/w;

    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    move-object v0, p1

    check-cast v0, Lo/k;

    iget-object v5, p0, Lo/X;->h:Lo/m;

    iget-object v6, p0, Lo/X;->i:LD2/c;

    iget v3, p0, Lo/X;->f:F

    iget-object v4, p0, Lo/X;->g:Lo/i;

    invoke-static/range {v0 .. v6}, Lo/e;->h(Lo/k;JFLo/i;Lo/m;LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
