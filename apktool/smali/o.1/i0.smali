.class public final Lo/i0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:Lo/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lo/i0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lo/i0;->e:Lo/i0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    new-instance v0, LT/w;

    sget-object v1, Lo/Y;->g:Lo/Y;

    invoke-direct {v0, v1}, LT/w;-><init>(LD2/c;)V

    invoke-virtual {v0}, LT/w;->d()V

    return-object v0
.end method
