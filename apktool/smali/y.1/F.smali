.class public final Ly/F;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Ly/b0;

.field public final synthetic h:LJ0/w;


# direct methods
.method public constructor <init>(ZZLy/b0;LB0/i;LJ0/w;)V
    .locals 0

    iput-boolean p1, p0, Ly/F;->e:Z

    iput-boolean p2, p0, Ly/F;->f:Z

    iput-object p3, p0, Ly/F;->g:Ly/b0;

    iput-object p5, p0, Ly/F;->h:LJ0/w;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x0

    const/4 v1, 0x1

    check-cast p1, LD0/g;

    iget-boolean v2, p0, Ly/F;->e:Z

    if-nez v2, :cond_4

    iget-boolean v2, p0, Ly/F;->f:Z

    if-nez v2, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v2, p0, Ly/F;->g:Ly/b0;

    iget-object v3, v2, Ly/b0;->e:LJ0/C;

    iget-object v4, v2, Ly/b0;->t:Ly/A;

    const/4 v5, 0x0

    if-eqz v3, :cond_1

    new-instance v6, LJ0/k;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, LJ0/a;

    invoke-direct {v7, p1, v1}, LJ0/a;-><init>(LD0/g;I)V

    const/4 v8, 0x2

    new-array v8, v8, [LJ0/i;

    aput-object v6, v8, v0

    aput-object v7, v8, v1

    invoke-static {v8}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v2, Ly/b0;->d:LA/A;

    invoke-virtual {v2, v1}, LA/A;->s(Ljava/util/List;)LJ0/w;

    move-result-object v1

    invoke-virtual {v3, v5, v1}, LJ0/C;->a(LJ0/w;LJ0/w;)V

    invoke-virtual {v4, v1}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v5, Lq2/y;->a:Lq2/y;

    :cond_1
    if-nez v5, :cond_3

    iget-object v1, p0, Ly/F;->h:LJ0/w;

    iget-object v2, v1, LJ0/w;->a:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    sget v3, LD0/I;->c:I

    iget-wide v5, v1, LJ0/w;->b:J

    const/16 v1, 0x20

    shr-long v7, v5, v1

    long-to-int v1, v7

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    long-to-int v3, v5

    const-string v5, "<this>"

    invoke-static {v5, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "replacement"

    invoke-static {v5, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-lt v3, v1, :cond_2

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2, v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v5, v2, v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    add-int/2addr p1, v1

    invoke-static {p1, p1}, Lm0/d;->p(II)J

    move-result-wide v1

    new-instance p1, LJ0/w;

    const/4 v3, 0x4

    invoke-direct {p1, v0, v3, v1, v2}, LJ0/w;-><init>(Ljava/lang/String;IJ)V

    invoke-virtual {v4, p1}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "End index ("

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ") is less than start index ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_2

    :cond_4
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_2
    return-object p1
.end method
